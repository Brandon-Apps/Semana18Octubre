package Controller

import Data.IDataManager
import Data.MemoryDataManager
import Entity.Person
import android.content.Context
import cr.ac.utn.R

class PersonController {

    private var dataManager: IDataManager = MemoryDataManager
    private lateinit var context: Context

    constructor(context: Context){

        this.context=context

    }

    fun addPerson(person: Person){

        try {

            dataManager.add(person)

        }
        catch (e: Exception){

            throw Exception(context.getString(R.string.ErrorMSG))

        }

    }



    fun updatePerson(person: Person){

        try {

            dataManager.update(person)

        }
        catch (e: Exception){

            throw Exception(context.getString(R.string.ErrorMSG))

        }

    }






    fun getById(id: String){
        try {
            val result = dataManager.getById(id)

            if (result == null) {
                throw Exception(context.getString(R.string.ErrorMSG))
            } else {

            }
            return result



        }










}