 interface JavaNotificacao {
    void enviar(String destinatario, String mensagem);
}

class EmailNotificacoes implements JavaNotificacao {

    public void enviar(String d, String m) {
        System.out.printf("Email para" + d + ",mensagem:" + m);
    }
}


class SmsNotificacao implements JavaNotificacao {

    public void enviar(String d, String m) {
        System.out.printf("Notificação para" + d + ",mensagem:" + m);
    }
}

class ServicoAlerta {

    private final JavaNotificacao javaNotificacao;

    ServicoAlerta(JavaNotificacao javaNotificacao) {
        this.javaNotificacao = javaNotificacao;
    }

    public void notificarCliente(String destinatario, String texto){
        javaNotificacao.enviar(destinatario, texto);
    }
}


class Main {

    public static void main(String[] args){
        JavaNotificacao notificacoes = new EmailNotificacoes();
        ServicoAlerta alerta = new ServicoAlerta(notificacoes);
        alerta.notificarCliente(" destinatario email", "mensagem email");

        JavaNotificacao sms = new SmsNotificacao();
        ServicoAlerta alertaSms = new ServicoAlerta(sms);
        alertaSms.notificarCliente("destinatário sms", "cliente sms");
    }
}

