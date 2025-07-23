package learn.library.domain;

import java.util.ArrayList;
import java.util.List;

public class Result<T> {
    private List<String> messages = new ArrayList<>();
    private T payload;
    private ResultType type = ResultType.SUCCESS;

    public boolean isSuccess(){
        return messages.isEmpty();
    }
    public List<String> getMessages() {
        return messages;
    }

    public void addMessage(String message, ResultType type){
        messages.add(message);
        this.type = type;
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

    public ResultType getType() {
        return type;
    }

    public void setType(ResultType resultType) {

    }
}
