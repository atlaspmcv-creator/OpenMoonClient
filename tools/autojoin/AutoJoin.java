/**
 * Test-only harness: waits for the main menu, then asks the client to connect
 * to a local server through GuiConnecting. Uses the original obfuscated names
 * so it can run on top of the patched jar.
 *
 * Target server can be overridden with -Dautojoin.host / -Dautojoin.port.
 */
public final class AutoJoin {
    public static void main(String[] args) throws Exception {
        final String host = System.getProperty("autojoin.host", "127.0.0.1");
        final int port = Integer.getInteger("autojoin.port", 25565);
        Thread t = new Thread(() -> {
            try {
                Thread.sleep(20000L);
                Class<?> mcClass = Class.forName("akz");
                Object mc = mcClass.getMethod("Iy").invoke(null);
                Class<?> screenClass = Class.forName("anp");
                Class<?> connectingClass = Class.forName("aru");
                java.lang.reflect.Constructor<?> ctor =
                        connectingClass.getConstructor(screenClass, mcClass, String.class, int.class);
                Runnable task = () -> {
                    try {
                        Object current = mcClass.getField("currentScreen").get(mc);
                        Object gui = ctor.newInstance(current, mc, host, port);
                        mcClass.getMethod("a", screenClass).invoke(mc, gui);
                        System.out.println("[AutoJoin] connect requested: " + host + ":" + port);
                    } catch (Throwable e) {
                        e.printStackTrace();
                    }
                };
                mcClass.getMethod("g", Runnable.class).invoke(mc, task);
            } catch (Throwable e) {
                e.printStackTrace();
            }
        }, "AutoJoin");
        t.setDaemon(true);
        t.start();
        Start.main(args);
    }
}
