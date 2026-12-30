import { Navigate } from "react-router-dom";
import { usuarioLogado } from "../../services/api";

function ProtectedRoute({ children }) {
  const user = usuarioLogado();

  if (!user) {
    return <Navigate to="/" replace />;
  }

  // Se estiver autenticado, renderiza a rota protegida
  return children;
}

export default ProtectedRoute;
