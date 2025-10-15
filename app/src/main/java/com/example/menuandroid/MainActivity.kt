package com.example.gerenciadorcontatos  // ajuste se seu package for diferente

import android.os.Bundle
import android.view.*
import android.widget.ImageButton
import android.widget.PopupMenu
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.menuandroid.R

class MainActivity : AppCompatActivity() {

    private lateinit var tvContato: TextView
    private lateinit var btnMaisOpcoes: ImageButton

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        tvContato = findViewById(R.id.tvContato)
        btnMaisOpcoes = findViewById(R.id.btnMaisOpcoes)

        // Registrar Context Menu (long press)
        registerForContextMenu(tvContato)

        // Configurar Popup Menu (botão ao lado)
        btnMaisOpcoes.setOnClickListener { view ->
            mostrarPopupMenu(view)
        }
    }

    // ---------- OPTIONS MENU ----------
    override fun onCreateOptionsMenu(menu: Menu?): Boolean {
        menuInflater.inflate(R.menu.options_menu, menu)
        return true
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        return when (item.itemId) {
            R.id.menu_adicionar -> {
                Toast.makeText(this, "Abrindo formulário para adicionar contato...", Toast.LENGTH_SHORT).show()
                true
            }
            R.id.menu_sobre -> {
                Toast.makeText(this, "App de Gerenciamento de Contatos - Feito em Kotlin", Toast.LENGTH_SHORT).show()
                true
            }
            else -> super.onOptionsItemSelected(item)
        }
    }

    // ---------- POPUP MENU ----------
    private fun mostrarPopupMenu(view: View) {
        val popup = PopupMenu(this, view)
        popup.menuInflater.inflate(R.menu.popup_menu, popup.menu)

        popup.setOnMenuItemClickListener { item ->
            when (item.itemId) {
                R.id.popup_ligar ->
                    Toast.makeText(this, "Ligando para João Silva...", Toast.LENGTH_SHORT).show()
                R.id.popup_sms ->
                    Toast.makeText(this, "Enviando SMS para João Silva...", Toast.LENGTH_SHORT).show()
                R.id.popup_email ->
                    Toast.makeText(this, "Enviando Email para João Silva...", Toast.LENGTH_SHORT).show()
            }
            true
        }
        popup.show()
    }

    // ---------- CONTEXT MENU ----------
    override fun onCreateContextMenu(
        menu: ContextMenu?,
        v: View?,
        menuInfo: ContextMenu.ContextMenuInfo?
    ) {
        super.onCreateContextMenu(menu, v, menuInfo)
        menuInflater.inflate(R.menu.context_menu, menu)
    }

    override fun onContextItemSelected(item: MenuItem): Boolean {
        return when (item.itemId) {
            R.id.context_editar -> {
                Toast.makeText(this, "Editando João Silva...", Toast.LENGTH_SHORT).show()
                true
            }
            R.id.context_deletar -> {
                Toast.makeText(this, "Deletando João Silva...", Toast.LENGTH_SHORT).show()
                true
            }
            R.id.context_compartilhar -> {
                Toast.makeText(this, "Compartilhando João Silva...", Toast.LENGTH_SHORT).show()
                true
            }
            else -> super.onContextItemSelected(item)
        }
    }
}
