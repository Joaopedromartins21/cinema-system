import { useState, useEffect } from 'react'
import { BrowserRouter as Router, Routes, Route } from 'react-router-dom'
import { Button } from '@/components/ui/button.jsx'
import { Card, CardContent, CardDescription, CardHeader, CardTitle } from '@/components/ui/card.jsx'
import { Badge } from '@/components/ui/badge.jsx'
import { Dialog, DialogContent, DialogDescription, DialogHeader, DialogTitle, DialogTrigger } from '@/components/ui/dialog.jsx'
import { Input } from '@/components/ui/input.jsx'
import { Label } from '@/components/ui/label.jsx'
import { Clock, Calendar, Star, MapPin, Users } from 'lucide-react'
import './App.css'

// Componente para exibir um filme
function FilmeCard({ filme, onSelecionarSessao }) {
  return (
    <Card className="w-full max-w-sm mx-auto hover:shadow-lg transition-shadow">
      <div className="relative">
        <img 
          src={filme.urlPoster} 
          alt={filme.titulo}
          className="w-full h-64 object-cover rounded-t-lg"
        />
        <Badge className="absolute top-2 right-2 bg-primary">
          {filme.classificacaoEtaria}
        </Badge>
      </div>
      <CardHeader>
        <CardTitle className="text-lg">{filme.titulo}</CardTitle>
        <CardDescription className="text-sm">
          <div className="flex items-center gap-2 mb-1">
            <Clock className="w-4 h-4" />
            {filme.duracaoMinutos} min
          </div>
          <div className="flex items-center gap-2">
            <Star className="w-4 h-4" />
            {filme.genero}
          </div>
        </CardDescription>
      </CardHeader>
      <CardContent>
        <p className="text-sm text-muted-foreground mb-4 line-clamp-3">
          {filme.sinopse}
        </p>
        <Button 
          onClick={() => onSelecionarSessao(filme)}
          className="w-full"
        >
          Ver Sessões
        </Button>
      </CardContent>
    </Card>
  )
}

// Componente para exibir sessões
function SessoesDialog({ filme, isOpen, onClose }) {
  const [sessoes, setSessoes] = useState([])
  const [loading, setLoading] = useState(false)

  useEffect(() => {
    if (isOpen && filme) {
      setLoading(true)
      fetch(`http://localhost:8080/api/sessoes?filmeId=${filme.id}`)
        .then(res => res.json())
        .then(data => {
          setSessoes(data)
          setLoading(false)
        })
        .catch(err => {
          console.error('Erro ao carregar sessões:', err)
          setLoading(false)
        })
    }
  }, [isOpen, filme])

  const formatarHorario = (horario) => {
    return new Date(horario).toLocaleString('pt-BR', {
      day: '2-digit',
      month: '2-digit',
      hour: '2-digit',
      minute: '2-digit'
    })
  }

  return (
    <Dialog open={isOpen} onOpenChange={onClose}>
      <DialogContent className="max-w-2xl">
        <DialogHeader>
          <DialogTitle>Sessões - {filme?.titulo}</DialogTitle>
          <DialogDescription>
            Escolha uma sessão para selecionar seus assentos
          </DialogDescription>
        </DialogHeader>
        
        {loading ? (
          <div className="flex justify-center py-8">
            <div className="animate-spin rounded-full h-8 w-8 border-b-2 border-primary"></div>
          </div>
        ) : (
          <div className="grid gap-4">
            {sessoes.map(sessao => (
              <SessaoCard key={sessao.id} sessao={sessao} filme={filme} />
            ))}
          </div>
        )}
      </DialogContent>
    </Dialog>
  )
}

// Componente para uma sessão individual
function SessaoCard({ sessao, filme }) {
  const [showAssentos, setShowAssentos] = useState(false)

  return (
    <>
      <Card className="cursor-pointer hover:bg-accent/50 transition-colors">
        <CardContent className="p-4">
          <div className="flex justify-between items-center">
            <div>
              <div className="flex items-center gap-2 mb-2">
                <Calendar className="w-4 h-4" />
                <span className="font-medium">
                  {formatarHorario(sessao.horarioInicio)}
                </span>
              </div>
              <div className="flex items-center gap-4 text-sm text-muted-foreground">
                <span>{sessao.tipoSessao}</span>
                <span className="font-semibold text-primary">
                  R$ {sessao.preco.toFixed(2)}
                </span>
              </div>
            </div>
            <Button onClick={() => setShowAssentos(true)}>
              Selecionar Assentos
            </Button>
          </div>
        </CardContent>
      </Card>

      <AssentosDialog 
        sessao={sessao}
        filme={filme}
        isOpen={showAssentos}
        onClose={() => setShowAssentos(false)}
      />
    </>
  )
}

// Componente para seleção de assentos
function AssentosDialog({ sessao, filme, isOpen, onClose }) {
  const [assentos, setAssentos] = useState([])
  const [assentosSelecionados, setAssentosSelecionados] = useState([])
  const [loading, setLoading] = useState(false)
  const [showCompra, setShowCompra] = useState(false)

  useEffect(() => {
    if (isOpen && sessao) {
      setLoading(true)
      fetch(`http://localhost:8080/api/sessoes/${sessao.id}/assentos`)
        .then(res => res.json())
        .then(data => {
          setAssentos(data)
          setLoading(false)
        })
        .catch(err => {
          console.error('Erro ao carregar assentos:', err)
          setLoading(false)
        })
    }
  }, [isOpen, sessao])

  const toggleAssento = (codigoAssento) => {
    setAssentosSelecionados(prev => 
      prev.includes(codigoAssento)
        ? prev.filter(a => a !== codigoAssento)
        : [...prev, codigoAssento]
    )
  }

  const getAssentoStatus = (assento) => {
    if (assento.status === 'VENDIDO') return 'ocupado'
    if (assentosSelecionados.includes(assento.codigoAssento)) return 'selecionado'
    return 'disponivel'
  }

  const getAssentoClass = (status) => {
    switch (status) {
      case 'ocupado': return 'bg-red-500 cursor-not-allowed'
      case 'selecionado': return 'bg-green-500 cursor-pointer'
      case 'disponivel': return 'bg-gray-300 hover:bg-gray-400 cursor-pointer'
      default: return 'bg-gray-300'
    }
  }

  return (
    <>
      <Dialog open={isOpen} onOpenChange={onClose}>
        <DialogContent className="max-w-4xl max-h-[80vh] overflow-y-auto">
          <DialogHeader>
            <DialogTitle>Selecionar Assentos</DialogTitle>
            <DialogDescription>
              {filme?.titulo} - {formatarHorario(sessao?.horarioInicio)} - {sessao?.tipoSessao}
            </DialogDescription>
          </DialogHeader>
          
          {loading ? (
            <div className="flex justify-center py-8">
              <div className="animate-spin rounded-full h-8 w-8 border-b-2 border-primary"></div>
            </div>
          ) : (
            <div className="space-y-6">
              {/* Tela do cinema */}
              <div className="text-center">
                <div className="bg-gray-800 text-white py-2 px-8 rounded-lg inline-block mb-4">
                  TELA
                </div>
              </div>

              {/* Mapa de assentos */}
              <div className="grid grid-cols-10 gap-2 max-w-2xl mx-auto">
                {assentos.map(assento => {
                  const status = getAssentoStatus(assento)
                  return (
                    <button
                      key={assento.id}
                      onClick={() => status !== 'ocupado' && toggleAssento(assento.codigoAssento)}
                      className={`w-8 h-8 rounded text-xs font-medium text-white ${getAssentoClass(status)}`}
                      disabled={status === 'ocupado'}
                      title={`Assento ${assento.codigoAssento} - ${status}`}
                    >
                      {assento.codigoAssento}
                    </button>
                  )
                })}
              </div>

              {/* Legenda */}
              <div className="flex justify-center gap-6 text-sm">
                <div className="flex items-center gap-2">
                  <div className="w-4 h-4 bg-gray-300 rounded"></div>
                  <span>Disponível</span>
                </div>
                <div className="flex items-center gap-2">
                  <div className="w-4 h-4 bg-green-500 rounded"></div>
                  <span>Selecionado</span>
                </div>
                <div className="flex items-center gap-2">
                  <div className="w-4 h-4 bg-red-500 rounded"></div>
                  <span>Ocupado</span>
                </div>
              </div>

              {/* Resumo e botão de compra */}
              {assentosSelecionados.length > 0 && (
                <div className="bg-accent p-4 rounded-lg">
                  <div className="flex justify-between items-center mb-4">
                    <div>
                      <p className="font-medium">Assentos selecionados:</p>
                      <p className="text-sm text-muted-foreground">
                        {assentosSelecionados.join(', ')}
                      </p>
                    </div>
                    <div className="text-right">
                      <p className="font-medium">Total:</p>
                      <p className="text-lg font-bold text-primary">
                        R$ {(sessao.preco * assentosSelecionados.length).toFixed(2)}
                      </p>
                    </div>
                  </div>
                  <Button 
                    onClick={() => setShowCompra(true)}
                    className="w-full"
                  >
                    Finalizar Compra
                  </Button>
                </div>
              )}
            </div>
          )}
        </DialogContent>
      </Dialog>

      <CompraDialog 
        sessao={sessao}
        filme={filme}
        assentosSelecionados={assentosSelecionados}
        isOpen={showCompra}
        onClose={() => setShowCompra(false)}
        onSuccess={() => {
          setShowCompra(false)
          onClose()
          setAssentosSelecionados([])
        }}
      />
    </>
  )
}

// Componente para finalizar compra
function CompraDialog({ sessao, filme, assentosSelecionados, isOpen, onClose, onSuccess }) {
  const [nomeCliente, setNomeCliente] = useState('')
  const [emailCliente, setEmailCliente] = useState('')
  const [loading, setLoading] = useState(false)

  const finalizarCompra = async () => {
    if (!nomeCliente || !emailCliente) {
      alert('Por favor, preencha todos os campos')
      return
    }

    setLoading(true)
    try {
      const response = await fetch(`http://localhost:8080/api/sessoes/${sessao.id}/comprar`, {
        method: 'POST',
        headers: {
          'Content-Type': 'application/json',
        },
        body: JSON.stringify({
          assentos: assentosSelecionados,
          nomeCliente,
          emailCliente
        })
      })

      if (response.ok) {
        const result = await response.json()
        alert(`Compra realizada com sucesso! Total: R$ ${result.valorTotal.toFixed(2)}`)
        onSuccess()
      } else {
        const error = await response.json()
        alert(`Erro na compra: ${error.erro || 'Erro desconhecido'}`)
      }
    } catch (err) {
      console.error('Erro na compra:', err)
      alert('Erro ao processar compra. Tente novamente.')
    } finally {
      setLoading(false)
    }
  }

  return (
    <Dialog open={isOpen} onOpenChange={onClose}>
      <DialogContent>
        <DialogHeader>
          <DialogTitle>Finalizar Compra</DialogTitle>
          <DialogDescription>
            Preencha seus dados para finalizar a compra dos ingressos
          </DialogDescription>
        </DialogHeader>
        
        <div className="space-y-4">
          <div className="bg-accent p-4 rounded-lg">
            <h4 className="font-medium mb-2">Resumo da Compra</h4>
            <p className="text-sm">{filme?.titulo}</p>
            <p className="text-sm text-muted-foreground">
              {formatarHorario(sessao?.horarioInicio)} - {sessao?.tipoSessao}
            </p>
            <p className="text-sm">Assentos: {assentosSelecionados.join(', ')}</p>
            <p className="font-bold text-primary">
              Total: R$ {(sessao?.preco * assentosSelecionados.length).toFixed(2)}
            </p>
          </div>

          <div className="space-y-2">
            <Label htmlFor="nome">Nome Completo</Label>
            <Input
              id="nome"
              value={nomeCliente}
              onChange={(e) => setNomeCliente(e.target.value)}
              placeholder="Seu nome completo"
            />
          </div>

          <div className="space-y-2">
            <Label htmlFor="email">Email</Label>
            <Input
              id="email"
              type="email"
              value={emailCliente}
              onChange={(e) => setEmailCliente(e.target.value)}
              placeholder="seu@email.com"
            />
          </div>

          <div className="flex gap-2">
            <Button variant="outline" onClick={onClose} className="flex-1">
              Cancelar
            </Button>
            <Button 
              onClick={finalizarCompra} 
              disabled={loading}
              className="flex-1"
            >
              {loading ? 'Processando...' : 'Confirmar Compra'}
            </Button>
          </div>
        </div>
      </DialogContent>
    </Dialog>
  )
}

// Função auxiliar para formatar horário
function formatarHorario(horario) {
  return new Date(horario).toLocaleString('pt-BR', {
    day: '2-digit',
    month: '2-digit',
    hour: '2-digit',
    minute: '2-digit'
  })
}

// Componente principal
function App() {
  const [filmes, setFilmes] = useState([])
  const [loading, setLoading] = useState(true)
  const [filmeSelecionado, setFilmeSelecionado] = useState(null)
  const [showSessoes, setShowSessoes] = useState(false)

  useEffect(() => {
    fetch('http://localhost:8080/api/filmes')
      .then(res => res.json())
      .then(data => {
        setFilmes(data)
        setLoading(false)
      })
      .catch(err => {
        console.error('Erro ao carregar filmes:', err)
        setLoading(false)
      })
  }, [])

  const handleSelecionarSessao = (filme) => {
    setFilmeSelecionado(filme)
    setShowSessoes(true)
  }

  return (
    <div className="min-h-screen bg-background">
      {/* Header */}
      <header className="bg-primary text-primary-foreground py-6">
        <div className="container mx-auto px-4">
          <h1 className="text-3xl font-bold text-center">CinemaSystem</h1>
          <p className="text-center mt-2 opacity-90">Seu cinema online</p>
        </div>
      </header>

      {/* Main Content */}
      <main className="container mx-auto px-4 py-8">
        <h2 className="text-2xl font-bold mb-6">Filmes em Cartaz</h2>
        
        {loading ? (
          <div className="flex justify-center py-12">
            <div className="animate-spin rounded-full h-12 w-12 border-b-2 border-primary"></div>
          </div>
        ) : (
          <div className="grid grid-cols-1 md:grid-cols-2 lg:grid-cols-3 xl:grid-cols-4 gap-6">
            {filmes.map(filme => (
              <FilmeCard 
                key={filme.id} 
                filme={filme} 
                onSelecionarSessao={handleSelecionarSessao}
              />
            ))}
          </div>
        )}
      </main>

      {/* Dialog de Sessões */}
      <SessoesDialog 
        filme={filmeSelecionado}
        isOpen={showSessoes}
        onClose={() => setShowSessoes(false)}
      />
    </div>
  )
}

export default App

