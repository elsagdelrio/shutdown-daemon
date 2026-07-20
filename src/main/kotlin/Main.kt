import java.time.LocalDateTime
import java.time.format.DateTimeFormatter
import java.net.DatagramPacket
import java.net.DatagramSocket

private const val PORT = 45454
private const val TOKEN = "patitoPesao"

fun main() {

    val socket = DatagramSocket(PORT)

    println("Shutdown daemon activo en puerto $PORT")

    while (true) {

        val buffer = ByteArray(1024)
        val packet = DatagramPacket(buffer, buffer.size)

        socket.receive(packet)

        val msg = String(packet.data, 0, packet.length)
        val ip = packet.address.hostAddress

        println("Recibido '$msg' desde $ip")

        if (msg == "SHUTDOWN:$TOKEN") {
            val horaActual = LocalDateTime.now()
            val formato = DateTimeFormatter.ofPattern("dd/MM/YY HH:mm:ss")

            println("Apagando sistema ahora... " + horaActual.format(formato))
            //Runtime.getRuntime().exec("shutdown now")
        }
    }
}
