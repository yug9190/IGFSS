package net;

import java.io.Serializable;

public class Request implements Serializable {
    private static final long serialVersionUID = 1L;

    private RequestType type;
    private Object payload; // OlderCouple, YoungFamily, or Integer (FIDN) etc.

    public Request(RequestType type, Object payload) {
        this.type = type;
        this.payload = payload;
    }

    public RequestType getType() { return type; }
    public Object getPayload() { return payload; }
}
