package com.example.sesion07eje02

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Entity
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.PrimaryKey
import androidx.room.Query
import androidx.room.Update

// ─────────────────────────────────────────────────────────────────
// EJERCICIO 30 — CRUD completo con Room para el sistema de proyecto
//
// ─────────────────────────────────────────────────────────────────

// ── 1. ENTITY ────────────────────────────────────────────────────
// Representa la tabla "productos" en SQLite.
// Cada propiedad = columna.

@Entity(tableName = "productos")
data class Producto(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val nombre: String,
    val categoria: String,
    val precio: Double,
    val stock: Int
)

// ── 2. DAO ───────────────────────────────────────────────────────
// Define las operaciones CRUD como funciones suspend.
// Room genera la implementación y valida el SQL en compilación.

@Dao
interface ProductoDao {

    // CREATE
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertar(producto: Producto): Long

    // READ — buscar por id
    @Query("SELECT * FROM productos WHERE id = :id LIMIT 1")
    suspend fun buscarPorId(id: Int): Producto?

    // READ — listar todos
    @Query("SELECT * FROM productos ORDER BY nombre ASC")
    suspend fun listarTodos(): List<Producto>

    // UPDATE
    @Update
    suspend fun actualizar(producto: Producto): Int

    // DELETE por objeto
    @Delete
    suspend fun eliminar(producto: Producto): Int

    // DELETE por id
    @Query("DELETE FROM productos WHERE id = :id")
    suspend fun eliminarPorId(id: Int): Int
}