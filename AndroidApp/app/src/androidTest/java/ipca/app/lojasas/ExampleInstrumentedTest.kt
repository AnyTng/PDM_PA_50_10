package ipca.app.lojasas

import androidx.test.ext.junit.runners.AndroidJUnit4
import org.junit.Test
import org.junit.runner.RunWith
import ipca.app.lojasas.ui.funcionario.stock.components.generateBarcodeBitmap
import kotlin.system.measureTimeMillis
import android.util.Log

@RunWith(AndroidJUnit4::class)
class ExampleInstrumentedTest {
    @Test
    fun benchmark_generateBarcodeBitmap() {
        // Warmup
        for (i in 0 until 10) {
            generateBarcodeBitmap("123456789012", 400, 100)
        }

        // Measure
        val time = measureTimeMillis {
            for (i in 0 until 100) {
                generateBarcodeBitmap("123456789012", 400, 100)
            }
        }
        Log.i("BENCHMARK", "Generated 100 barcodes in $time ms")
        Log.i("BENCHMARK", "Average time per barcode: ${time / 100.0} ms")
        println("BENCHMARK_RESULT: Generated 100 barcodes in $time ms")
        println("BENCHMARK_RESULT: Average time per barcode: ${time / 100.0} ms")
    }
}
