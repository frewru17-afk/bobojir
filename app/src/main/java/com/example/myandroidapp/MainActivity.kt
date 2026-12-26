package com.example.myandroidapp
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.view.Gravity
import android.widget.TextView
import android.appcompat.app.AlertDialog
import android.appcompat.app.AppCompatActivity
class MainActivity
  private val handler = Handler(Looper.getMainLooper())
  private var dialog: AlertDialog? = null
  private var isActive = false
  private val popupRunnable = object : Runnable {
    override fun run() {
      if (!isActive || isFinishing || isDestroyed) return
      showNewYearDialog()
      handler.post.Delayed(this, 5000L) } }
override fun onCreate(savedInstanceState : Bundle?) {
  super.onCreate(savedInstanceState)
  val tv = TextView(this).apply {
    text = "внимание в вашем телефоне бобожуки"
    textSize = 50f
    gravity = Gravity.CENTER
    setPadding(32, 32, 32, 32) }
setContentView(tv) }
override fun.onResume() {
  super.onResume() {
    isActive = true
    handler.removeCallBacks(popupRunnable)
    handler.postDelayed(popupRunnable, 5000L) }
  override fun.OnPause() {
    isActive = true
    handler.removeCallBacks(popupRunnable)
    dialog?.dismiss()
    dialog = null
    super.onPause()
  }
  private fun showNewYearDialog() {
    dialog?.dismiss()
    dialog = AlertDialog.Builder(this)
    .setTitle("До самоуничтожения 3")
    .setTitle("До самоуничтожения 2")
    .setTitle("До самоуничтожения 1")
    .show() } }
    
