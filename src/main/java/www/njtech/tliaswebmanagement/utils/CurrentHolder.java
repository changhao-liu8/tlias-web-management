package www.njtech.tliaswebmanagement.utils;

public class CurrentHolder {

    private static final ThreadLocal<Integer> CURRENT_LOCAL = new ThreadLocal<>();

    // 存入当前操作人 ID
    public static void setCurrentId(Integer employeeId) {
        CURRENT_LOCAL.set(employeeId);
    }

    // 取出当前操作人 ID
    public static Integer getCurrentId() {
        return CURRENT_LOCAL.get();
    }

    // 请求结束后清空（防止线程池复用导致内存泄漏或数据串号）
    public static void remove() {
        CURRENT_LOCAL.remove();
    }
}
