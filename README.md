# Sistema de Cinema

Um sistema completo de cinema desenvolvido com Java Spring Boot (backend) e React (frontend), permitindo que clientes visualizem filmes em cartaz, selecionem sessões, escolham assentos e comprem ingressos.

## 🎬 Funcionalidades

### Backend (Spring Boot)
- **API REST** completa para gerenciamento de cinema
- **Entidades**: Filme, Sessão, Ingresso, Sala
- **Funcionalidades**:
  - Listagem de filmes em cartaz
  - Consulta de sessões por filme
  - Visualização de assentos disponíveis/ocupados
  - Sistema de compra de ingressos
  - Validação de dados e regras de negócio

### Frontend (React)
- **Interface moderna e responsiva**
- **Funcionalidades**:
  - Catálogo de filmes com posters e informações
  - Seleção de sessões com horários e preços
  - Mapa interativo de assentos
  - Formulário de compra com validação
  - Feedback visual para status dos assentos

## 🚀 Tecnologias Utilizadas

### Backend
- **Java 17**
- **Spring Boot 3.4.0**
- **Spring Data JPA**
- **Spring Security**
- **H2 Database** (desenvolvimento)
- **Maven**

### Frontend
- **React 18**
- **Vite**
- **Tailwind CSS**
- **Shadcn/UI Components**
- **Lucide Icons**

## 📋 Pré-requisitos

- **Java 17** ou superior
- **Node.js 18** ou superior
- **Maven** (incluído no projeto via wrapper)
- **Git**

## 🛠️ Como Executar

### 1. Clone o repositório
```bash
git clone https://github.com/Joaopedromartins21/cinema-system.git
cd cinema-system
```

### 2. Execute o Backend
```bash
cd backend
./mvnw spring-boot:run
```
O backend estará disponível em: `http://localhost:8080`

### 3. Execute o Frontend
```bash
cd frontend/cinema-frontend
npm install
npm run dev
```
O frontend estará disponível em: `http://localhost:5173`

## 📚 API Endpoints

### Filmes
- `GET /api/filmes` - Lista todos os filmes em cartaz
- `GET /api/filmes/{id}` - Busca filme por ID

### Sessões
- `GET /api/sessoes?filmeId={id}` - Lista sessões de um filme
- `GET /api/sessoes/{id}` - Busca sessão por ID
- `GET /api/sessoes/{id}/assentos` - Lista assentos de uma sessão

### Compra de Ingressos
- `POST /api/sessoes/{id}/comprar` - Compra ingressos para uma sessão

#### Exemplo de payload para compra:
```json
{
  "assentos": ["A1", "A2"],
  "nomeCliente": "João Silva",
  "emailCliente": "joao@email.com"
}
```

## 🎯 Fluxo de Uso

1. **Visualizar Filmes**: O cliente vê os filmes em cartaz na página inicial
2. **Selecionar Sessão**: Clica em "Ver Sessões" e escolhe horário e tipo de sessão
3. **Escolher Assentos**: Visualiza o mapa da sala e seleciona assentos disponíveis
4. **Finalizar Compra**: Preenche dados pessoais e confirma a compra
5. **Confirmação**: Recebe confirmação com detalhes da compra

## 🗄️ Estrutura do Banco de Dados

### Entidades Principais
- **Filme**: título, sinopse, duração, gênero, classificação, diretor
- **Sessão**: horário, preço, tipo (2D/3D/IMAX)
- **Ingresso**: código do assento, status, dados do cliente
- **Sala**: nome, capacidade, tipo

### Relacionamentos
- Um filme pode ter várias sessões
- Uma sessão pode ter vários ingressos
- Uma sala pode ter várias sessões

## 🔧 Configurações

### Backend
- **Porta**: 8080
- **Banco**: H2 (em memória)
- **Console H2**: `http://localhost:8080/h2-console`
- **CORS**: Configurado para aceitar requisições do frontend

### Frontend
- **Porta**: 5173
- **API Base URL**: `http://localhost:8080/api`

## 📱 Responsividade

O sistema foi desenvolvido com design responsivo, funcionando perfeitamente em:
- 💻 Desktop
- 📱 Tablets
- 📱 Smartphones

## 🎨 Design

- **Tema**: Moderno e limpo
- **Cores**: Esquema escuro com acentos em verde
- **Componentes**: Shadcn/UI para consistência visual
- **Ícones**: Lucide React para ícones modernos

## 🧪 Dados de Teste

O sistema vem com dados pré-carregados:
- **3 filmes** populares (Vingadores, Homem-Aranha, Top Gun)
- **3 sessões** com horários diferentes
- **Assentos** organizados em fileiras (A-J, 1-10)

## 🚀 Deploy

### Backend
O backend pode ser deployado em qualquer plataforma que suporte Java:
- Heroku
- AWS
- Google Cloud
- Azure

### Frontend
O frontend pode ser deployado em:
- Vercel
- Netlify
- GitHub Pages
- AWS S3

## 🤝 Contribuição

1. Faça um fork do projeto
2. Crie uma branch para sua feature (`git checkout -b feature/AmazingFeature`)
3. Commit suas mudanças (`git commit -m 'Add some AmazingFeature'`)
4. Push para a branch (`git push origin feature/AmazingFeature`)
5. Abra um Pull Request

## 📄 Licença

Este projeto está sob a licença MIT. Veja o arquivo [LICENSE](LICENSE) para mais detalhes.

## 👨‍💻 Autor

**João Pedro Martins**
- GitHub: [@Joaopedromartins21](https://github.com/Joaopedromartins21)

---

⭐ Se este projeto te ajudou, considere dar uma estrela!
