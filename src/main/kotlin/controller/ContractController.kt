package ru.job4j.controller

import io.ktor.http.HttpStatusCode
import io.ktor.server.request.receive
import io.ktor.server.response.respond
import io.ktor.server.routing.RoutingCall
import ru.job4j.entity.Contract
import java.util.UUID
import java.util.concurrent.ConcurrentHashMap
import java.util.concurrent.CopyOnWriteArrayList

class ContractController {
    private val mem = ConcurrentHashMap<String, CopyOnWriteArrayList<Contract>>()

    suspend fun createPersonalAgreementContract(call: RoutingCall) {
        val contract = call.receive<Contract>()

        try {
            val validClientId =UUID.fromString(contract.clientId)

            val created = Contract(
                id = UUID.randomUUID().toString(),
                clientId = validClientId.toString()
            )

            val contracts = mem.getOrPut(contract.clientId) { CopyOnWriteArrayList() }
            contracts.add(created)

            call.respond(created)

        } catch (e: IllegalArgumentException) {
            call.respond(HttpStatusCode.BadRequest, "Wrong clientId : ${e.message}")
        }
    }

    suspend fun getContracts(call: RoutingCall) {
        val clientId = call.parameters["clientId"]
        val contracts = mem[clientId].orEmpty()
        call.respond(contracts)
    }
}