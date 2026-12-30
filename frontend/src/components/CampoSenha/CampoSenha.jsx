import { useState } from "react";
import { FaEye, FaEyeSlash } from "react-icons/fa";
import styles from "./CampoSenha.module.css";

function CampoSenha({ label, ...props }) {
  const [visivel, setVisivel] = useState(false);

  return (
    <div className={styles.campo}>
      <input {...props} type={visivel ? "text" : "password"} placeholder={label} title={label} aria-label={label} required />
      <button
        type="button"
        className={styles.olho}
        onClick={() => setVisivel(!visivel)}
        aria-label={visivel ? "Ocultar senha" : "Mostrar senha"}
        aria-pressed={visivel}
      >
        {visivel ? <FaEyeSlash /> : <FaEye />}
      </button>
    </div>
  );
}

export default CampoSenha;
