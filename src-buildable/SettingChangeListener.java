import java.util.function.BiConsumer;

public interface SettingChangeListener<T> extends BiConsumer<T, T> {
}
