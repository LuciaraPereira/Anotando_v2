import { FaTrash, FaEdit } from "react-icons/fa";
import styles from "./Actions.module.css";

function Actions ({nota, excluirNota, abrirEdicao}){

    return(
    <section className={styles.containerActions}>
        <button className={styles.btnsActions} aria-label="Excluir nota" onClick={() => excluirNota(nota.id)}> 
            <FaTrash />
        </button>
        <button className={styles.btnsActions} aria-label="Editar nota" onClick={() => abrirEdicao(nota)}>
            <FaEdit />
        </button>       
    </section>

    );
}

export default Actions; 