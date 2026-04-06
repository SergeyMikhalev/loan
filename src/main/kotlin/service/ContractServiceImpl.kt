package ru.job4j.service

import ru.job4j.entity.Contract
import ru.job4j.filter.ContractFilter
import ru.job4j.repository.ContractRepository
import java.util.UUID

class ContractServiceImpl(
    private val contractRepository: ContractRepository
) : ContractService {
    override fun createPersonalAgreementContract(req: Contract): Contract {
        // проверка, что clientId является UUID
        // если не является, будет проброшено исключение IllegalArgumentException
        // обрабатываемое в контроллере
        UUID.fromString(req.clientId)

        return contractRepository.createContract(req)
    }

    override fun getContracts(filter: ContractFilter): List<Contract> {
        return contractRepository.getContracts(filter)
    }

    override fun signContract(id: String): Contract {
        return contractRepository.signContract(id)
            ?: throw IllegalArgumentException("Cant found contract with id = $id")
    }
}