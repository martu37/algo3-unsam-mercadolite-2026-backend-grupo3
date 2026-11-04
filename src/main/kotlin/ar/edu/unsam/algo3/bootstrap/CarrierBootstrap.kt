package ar.edu.unsam.algo3.bootstrap

import ar.edu.unsam.algo3.domain.Carrier
import ar.edu.unsam.algo3.domain.CarrierStatus
import ar.edu.unsam.algo3.repository.CarrierRepository
import org.springframework.beans.factory.InitializingBean
import org.springframework.stereotype.Component

@Component
class CarrierBootstrap(private val carrierRepository: CarrierRepository) : InitializingBean {

    override fun afterPropertiesSet() {
        listOf(
            Carrier(id= 1,name = "Andreani", phone = "0810-122-1112", coverage = "Nacional"),
            Carrier(id= 2,name = "OCA", phone = "0810-999-6222", coverage = "Nacional"),
            Carrier(id= 3,name = "Correo Argentino", phone = "0800-267-7287", coverage = "Nacional"),
            Carrier(id= 4,name = "Urbano", phone = "011-4000-1000", coverage = "AMBA y Litoral"),
            Carrier(
                id= 5,
                name = "Cruz del Sur",
                phone = "0810-222-2789",
                coverage = "Patagonia",
                carrierStatus = CarrierStatus.INACTIVE
            ),
        ).forEach { carrierRepository.add(it) }
    }
}
