package net;

import java.io.Serializable;

public enum RequestType implements Serializable {
    REGISTER_OLDER,
    REGISTER_YOUNG,
    LIST_FIDN,
    GET_DETAILS
}
