package ru.job4j.controller

import io.ktor.http.HttpStatusCode
import io.ktor.server.request.receive
import io.ktor.server.response.respond
import io.ktor.server.routing.RoutingCall
import ru.job4j.entity.Contract
import ru.job4j.filter.ContractFilter
import ru.job4j.service.ContractService


class ContractController(
    private val contractService: ContractService
) {
    suspend fun createPersonalAgreementContract(call: RoutingCall) {
        val req = call.receive<Contract>()
        try {
            val resp = contractService.createPersonalAgreementContract(req)
            call.respond(resp)
        } catch (e: IllegalArgumentException) {
            call.respond(HttpStatusCode.BadRequest, "Wrong clientId : ${e.message}")
        }

    }

    suspend fun getContracts(call: RoutingCall) {
        val clientId = call.parameters["clientId"]
        require(clientId != null) { "clientId is empty" }

        val resp = contractService.getContracts(
            ContractFilter(clientId = clientId)
        )
        call.respond(resp)
    }

    suspend fun signPersonalAgreementContract(call: RoutingCall) {
        val id = call.parameters["id"]
        require(id != null) { "Contract id is empty" }
        try {
            val resp = contractService.signContract(id)
            call.respond(resp)
        } catch (e: IllegalArgumentException) {
            call.respond(HttpStatusCode.BadRequest, "${e.message}")
        }

    }

}
