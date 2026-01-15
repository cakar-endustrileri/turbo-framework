package tr.com.cakar.endustrileri.turbo.dynamicproxy;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class ProxyExchange {
    private final List<ProxyAction> orderedActions;
    private final Object[] params;
    private Object result;
    private final Map<String, Object> sessionMap;

    private String methodKey;
    private int position;


    public static ProxyExchange of(List<ProxyAction> orderedActions, Object... params) {
        return new ProxyExchange(orderedActions, params);
    }

    public static ProxyExchange of(String methodKey, List<ProxyAction> orderedActions, Object... params) {
        return new ProxyExchange(methodKey,orderedActions, params);
    }

    private ProxyExchange(String methodKey, List<ProxyAction> orderedActions, Object... params) {
        this.methodKey = methodKey;
        this.orderedActions = orderedActions;
        this.params = params;
        this.sessionMap = new HashMap<>();
        this.position = 0;
    }

    private ProxyExchange(List<ProxyAction> orderedActions, Object... params) {
        this.orderedActions = orderedActions;
        this.params = params;
        this.sessionMap = new HashMap<>();
        this.position = 0;
    }

    public ProxyExchange next() {
        if (position < orderedActions.size()) {
            ProxyAction nextAction = orderedActions.get(position);
            position = position + 1;
            nextAction.doProxy(this);
        }
        return this;
    }

    public Object getResult() {
        return result;
    }

    public void setResult(Object result) {
        this.result = result;
    }

    public <P> P getParamAs(int index) {
        return (P) getParam(index);
    }

    public Object getParam(int index) {
        return this.params.length > index
                ? params[index]
                : null;
    }

    public Object[] getParams() {
        return params;
    }

    public void putSession(String key, Object value) {
        this.sessionMap.put(key, value);
    }

    public Object readSession(String key) {
        return this.sessionMap.getOrDefault(key, null);
    }

    public <V> V readSessionAs(String key) {
        return (V) readSession(key);
    }

    public String getMethodKey() {
        return methodKey;
    }

    public void setMethodKey(String methodKey) {
        this.methodKey = methodKey;
    }
}
