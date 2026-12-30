import { BrowserRouter, Route, Routes } from 'react-router-dom';
import { lazy, Suspense } from 'react';
import Inicio from './assets/pages/Inicio';

const HomeAnotacao = lazy(() => import('./assets/pages/HomeAnotacoes'));
import ProtectedRoute from './components/ProtectedRoute/ProtectedRoute';

function App() {

  return (
    
    <BrowserRouter>
      <Routes>
        <Route path='/' element={<Inicio/>} />
        <Route 
          path='/notas' 
          element={
            <ProtectedRoute>
              <Suspense fallback={<p>Carregando...</p>}>
                <HomeAnotacao />
              </Suspense>
            </ProtectedRoute>
          } 
        />

      </Routes>
    </BrowserRouter>
    
  )
}

export default App
