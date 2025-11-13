package com.backlogin.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.backlogin.entities.Sensor;
import com.backlogin.repository.SensorRepository;

@Service
public class SensorService {
	@Autowired
	private final SensorRepository sensorRepository;
	
	public SensorService(SensorRepository sensorRepository) {
		this.sensorRepository = sensorRepository;
	}
	
	public List<Sensor> buscarTodosSensor() {
		return sensorRepository.findAll();
	}
	
	public Sensor buscarSensorPorId(Long idSens) {
		Optional<Sensor> sensor = sensorRepository.findById(idSens);
		return sensor.orElse(null);
	}
	
	public Sensor salvarSensor(Sensor Sensor) {
		return sensorRepository.save(Sensor);
	}
	
	public Sensor atualizarSensor(Long idSens, Sensor atSensor) {
		Optional<Sensor> exeSensor = sensorRepository.findById(idSens);
		if (exeSensor.isPresent()) {
			atSensor.setIdSens(idSens);
			return sensorRepository.save(atSensor);
		} else {
			return null;
		}
	}
	
	public Boolean apagarSensor(Long idSens) {
		Optional<Sensor> exeSensor = sensorRepository.findById(idSens);
		if (exeSensor.isPresent()) {
			sensorRepository.deleteById(idSens);
			return true;
		} else {
			return false;
		}
	}
	
}
