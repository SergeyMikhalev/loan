package ru.job4j.repository

import ru.job4j.entity.Contract
import ru.job4j.filter.ContractFilter
import java.util.UUID
import java.util.concurrent.ConcurrentHashMap

class ContractRepositoryPgSql: ContractRepository {
    private val mem = ConcurrentHashMap<String, Contract>()

    override fun createContract(contract: Contract): Contract {
        val created = contract.copy(
            id = UUID.randomUUID().toString(),
            signed = false
        )
        val ok = mem.putIfAbsent(created.id, created) == null

        require(ok) { "Previous value associated" }

        return created
    }

    override fun getContracts(filter: ContractFilter): List<Contract> {
        return mem.values.filter {
            it.clientId == filter.clientId
        }
    }

    override fun signContract(id: String): Contract? {
        val contract = mem[id]
        contract?.signed = true
        return contract?.copy()
    }
}