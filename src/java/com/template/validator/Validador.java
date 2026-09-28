package validator;

// Interface para defini um contrato de validação

import com.template.model.AlunosDTO;

public interface Validador<T> {
    boolean validar(T valor);
    String getMensagemErro();
    T getValor();
}
