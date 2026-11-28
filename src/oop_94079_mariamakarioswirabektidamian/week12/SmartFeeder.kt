package oop_94079_mariamakarioswirabektidamian.week12
fun dispenseKibble(
    requestedGram: Int,
    availableGram: Int,
    isJammed: Boolean
): Int {
    require(requestedGram > 0) {
        "Porsi kibble harus lebih dari 0 gr"
    }

    // Validasi kondisi hardware
    if (isJammed) {
        throw DispenserJamException()
    }

    if (requestedGram > availableGram) {
        throw FoodEmptyException(requestedGram, availableGram)
    }

    println("Kibble berhasil dikeluarkan!")

    return availableGram - requestedGram
}

fun main() {

    var currentKibbleStock = 50

    println("===== SMART AUTO-FEEDER SYSTEM =====")

    println("\n--- Jadwal Makan Pagi ---")

    try {
        currentKibbleStock = dispenseKibble(
            requestedGram = 80,
            availableGram = currentKibbleStock,
            isJammed = false
        )

    } catch (e: DispenserJamException) {
        println("Error Hardware: ${e.message}")

    } catch (e: FoodEmptyException) {
        println("Error Stok: ${e.message}")

    } catch (e: Exception) {
        println("Error Tidak Diketahui: ${e.message}")

    } finally {
        println("Siklus pengecekan dispenser pagi selesai.")
    }

    // JADWAL MAKAN 2: SORE
    println("\n--- Jadwal Makan Sore ---")

    runCatching {
        dispenseKibble(
            requestedGram = 30,
            availableGram = 1000,
            isJammed = false
        )
    }
        .onSuccess { newStock ->
            currentKibbleStock = newStock

            println(
                "Makan sore sukses! Sisa stok kibble: $currentKibbleStock gr"
            )
        }
        .onFailure { error ->
            println("Peringatan ke Pemilik: ${error.message}")
            println("(Opsional: Berikan chicken jerky secara manual)")
        }

    println("\n===== SMART AUTO-FEEDER SELESAI =====")
}

