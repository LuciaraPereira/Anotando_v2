import axios from 'axios';

// Front e back na mesma origem: não precisa de URL nem de CORS
const api = axios.create({ baseURL: '/api' });

export function usuarioLogado() {
  try {
    const usuario = JSON.parse(localStorage.getItem('usuario'));
    return usuario?.token ? usuario : null;
  } catch {
    return null;
  }
}

api.interceptors.request.use((config) => {
  const usuario = usuarioLogado();
  if (usuario && !config.url.startsWith('/usuarios')) {
    config.headers.Authorization = `Bearer ${usuario.token}`;
  }
  return config;
});

// Token expirado ou inválido: volta para o início
api.interceptors.response.use(undefined, (erro) => {
  if (erro.response?.status === 401 && !erro.config.url.startsWith('/usuarios')) {
    localStorage.removeItem('usuario');
    window.location.assign('/');
  }
  return Promise.reject(erro);
});

export default api;
