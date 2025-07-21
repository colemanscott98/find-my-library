package learn.library.domain;

import java.util.List;

public class Result<T> {
    private List<String> messages;
    private T payload;

    public boolean isSuccess(){
        return !messages.isEmpty();
    }
    public List<String> getMessages() {
        return messages;
    }

    public void addMessage(String message){
        messages.add(message);
    }

    public void setMessages(List<String> messages) {
        this.messages = messages;
    }

    public T getPayload() {
        return payload;
    }

    public void setPayload(T payload) {
        this.payload = payload;
    }
}
