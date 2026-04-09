package ipca.app.lojasas

import org.junit.Test
import ipca.app.lojasas.ui.funcionario.stock.components.generateBarcodeBitmap
import kotlin.system.measureTimeMillis
import org.junit.runner.RunWith

class ExampleUnitTest {
    @Test
    fun benchmark_generateBarcodeBitmap() {
        // Warmup
        for (i in 0 until 10) {
            try {
                generateBarcodeBitmap("123456789012", 400, 100)
            } catch (e: Exception) {}
        }

        // Measure
        val time = measureTimeMillis {
            for (i in 0 until 100) {
                try {
                    generateBarcodeBitmap("123456789012", 400, 100)
                } catch (e: Exception) {}
            }
        }
        System.err.println("BENCHMARK_RESULT: Generated 100 barcodes in $time ms")
        System.err.println("BENCHMARK_RESULT: Average time per barcode: ${time / 100.0} ms")
    }
}
