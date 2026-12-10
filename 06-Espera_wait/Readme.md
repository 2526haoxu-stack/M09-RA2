1. ¿Por qué se detiene la ejecución al cabo de un tiempo?

    Se produce un deadlock. Cuando las plazas llegan a 0, cualquier asistente que intenta reservar se queda en wait(). Eso incluye a los que ya tienen reserva, porque al elegir "reservar" de nuevo también esperan. Con el tiempo, los 10 hilos acaban dentro de wait(). Como nadie queda activo para cancelar y llamar a notifyAll(), nadie despierta a nadie y el programa se queda colgado sin terminar. Por eso la salida esperada acaba con muchos "no ha pogut cancel·lar" y plazas a 0.

2. Què passaria si en lloc de una probabilitat de 50%-50% fora 70%(ferReserva)-30%(cancel·lar)? I si foren al revés les probabilitats? -> Mostra la posició de codi modificada i la sortda en cada un dels 2 casos

    50%-50%:
    codi:
    if (Math.random() > PROBABILITAT) es.ferReserva(this);
    else es.cancelaReserva(this);

    resultat:
    Assistent-0 no ha pogut cancel·lat una reserva inexistent. Places disponibles: 5
    Assistent-1 no ha pogut cancel·lat una reserva inexistent. Places disponibles: 5
    Assistent-3 no ha pogut cancel·lat una reserva inexistent. Places disponibles: 5
    Assistent-6 no ha pogut cancel·lat una reserva inexistent. Places disponibles: 5
    Assistent-9 no ha pogut cancel·lat una reserva inexistent. Places disponibles: 5
    Assistent-4 no ha pogut cancel·lat una reserva inexistent. Places disponibles: 5
    Assistent-7 ha fet una reserva. Places disponibles: 4
    Assistent-5 no ha pogut cancel·lat una reserva inexistent. Places disponibles: 4
    Assistent-2 ha fet una reserva. Places disponibles: 3
    Assistent-8 no ha pogut cancel·lat una reserva inexistent. Places disponibles: 3
    Assistent-6 no ha pogut cancel·lat una reserva inexistent. Places disponibles: 3
    Assistent-1 ha fet una reserva. Places disponibles: 2
    Assistent-1 ha cancel·lar una reserva. Places disponibles: 3
    Assistent-2 ha fet una reserva. Places disponibles: 2
    Assistent-9 ha fet una reserva. Places disponibles: 1
    Assistent-3 no ha pogut cancel·lat una reserva inexistent. Places disponibles: 1
    Assistent-4 ha fet una reserva. Places disponibles: 0
    Assistent-5 no ha pogut cancel·lat una reserva inexistent. Places disponibles: 0
    Assistent-4 ha cancel·lar una reserva. Places disponibles: 1
    Assistent-6 ha fet una reserva. Places disponibles: 0
    Assistent-0 no ha pogut cancel·lat una reserva inexistent. Places disponibles: 0
    Assistent-8 no ha pogut cancel·lat una reserva inexistent. Places disponibles: 0
    Assistent-2 ha cancel·lar una reserva. Places disponibles: 1
    Assistent-7 ha fet una reserva. Places disponibles: 0
    Assistent-3 no ha pogut cancel·lat una reserva inexistent. Places disponibles: 0
    Assistent-6 ha cancel·lar una reserva. Places disponibles: 1
    Assistent-5 ha fet una reserva. Places disponibles: 0
    Assistent-0 no ha pogut cancel·lat una reserva inexistent. Places disponibles: 0
    Assistent-4 no ha pogut cancel·lat una reserva inexistent. Places disponibles: 0
    Assistent-4 no ha pogut cancel·lat una reserva inexistent. Places disponibles: 0
    Assistent-4 no ha pogut cancel·lat una reserva inexistent. Places disponibles: 0
    Assistent-2 ha cancel·lar una reserva. Places disponibles: 1
    Assistent-9 ha fet una reserva. Places disponibles: 0
    Assistent-9 ha cancel·lar una reserva. Places disponibles: 1
    Assistent-3 ha fet una reserva. Places disponibles: 0
    Assistent-3 ha cancel·lar una reserva. Places disponibles: 1
    Assistent-2 ha fet una reserva. Places disponibles: 0
    Assistent-2 ha cancel·lar una reserva. Places disponibles: 1
    Assistent-4 ha fet una reserva. Places disponibles: 0
    Assistent-2 no ha pogut cancel·lat una reserva inexistent. Places disponibles: 0

    70%-30%:
    codi:
    if (Math.random() < 0.7f) es.ferReserva(this);
    else es.cancelaReserva(this);

    resultat:
    Assistent-0 ha fet una reserva. Places disponibles: 4
    Assistent-8 no ha pogut cancel·lat una reserva inexistent. Places disponibles: 4
    Assistent-9 no ha pogut cancel·lat una reserva inexistent. Places disponibles: 4
    Assistent-7 ha fet una reserva. Places disponibles: 3
    Assistent-3 ha fet una reserva. Places disponibles: 2
    Assistent-2 ha fet una reserva. Places disponibles: 1
    Assistent-6 ha fet una reserva. Places disponibles: 0
    Assistent-9 no ha pogut cancel·lat una reserva inexistent. Places disponibles: 0
    Assistent-9 no ha pogut cancel·lat una reserva inexistent. Places disponibles: 0

    30%-70%
    codi:
    if (Math.random() > 0.7f) es.ferReserva(this);
    else es.cancelaReserva(this);

    resultat:
    Assistent-1 no ha pogut cancel·lat una reserva inexistent. Places disponibles: 5
    Assistent-0 ha fet una reserva. Places disponibles: 4
    Assistent-3 no ha pogut cancel·lat una reserva inexistent. Places disponibles: 4
    Assistent-4 no ha pogut cancel·lat una reserva inexistent. Places disponibles: 4
    Assistent-9 ha fet una reserva. Places disponibles: 3
    Assistent-6 ha fet una reserva. Places disponibles: 2
    Assistent-7 ha fet una reserva. Places disponibles: 1
    Assistent-8 no ha pogut cancel·lat una reserva inexistent. Places disponibles: 1
    Assistent-2 no ha pogut cancel·lat una reserva inexistent. Places disponibles: 1
    Assistent-5 no ha pogut cancel·lat una reserva inexistent. Places disponibles: 1
    Assistent-0 ha fet una reserva. Places disponibles: 0
    Assistent-8 no ha pogut cancel·lat una reserva inexistent. Places disponibles: 0
    Assistent-0 ha cancel·lar una reserva. Places disponibles: 1
    Assistent-2 no ha pogut cancel·lat una reserva inexistent. Places disponibles: 1
    Assistent-0 ha cancel·lar una reserva. Places disponibles: 2
    Assistent-3 no ha pogut cancel·lat una reserva inexistent. Places disponibles: 2
    Assistent-7 ha cancel·lar una reserva. Places disponibles: 3
    Assistent-4 no ha pogut cancel·lat una reserva inexistent. Places disponibles: 3
    Assistent-3 ha fet una reserva. Places disponibles: 2
    Assistent-9 ha cancel·lar una reserva. Places disponibles: 3
    Assistent-0 no ha pogut cancel·lat una reserva inexistent. Places disponibles: 3
    Assistent-1 no ha pogut cancel·lat una reserva inexistent. Places disponibles: 3
    Assistent-5 no ha pogut cancel·lat una reserva inexistent. Places disponibles: 3
    Assistent-6 ha cancel·lar una reserva. Places disponibles: 4
    Assistent-4 no ha pogut cancel·lat una reserva inexistent. Places disponibles: 4
    Assistent-3 ha fet una reserva. Places disponibles: 3
    Assistent-0 no ha pogut cancel·lat una reserva inexistent. Places disponibles: 3
    Assistent-8 ha fet una reserva. Places disponibles: 2
    Assistent-2 no ha pogut cancel·lat una reserva inexistent. Places disponibles: 2
    Assistent-1 no ha pogut cancel·lat una reserva inexistent. Places disponibles: 2
    Assistent-7 ha fet una reserva. Places disponibles: 1
    Assistent-9 ha fet una reserva. Places disponibles: 0
    Assistent-8 ha cancel·lar una reserva. Places disponibles: 1
    Assistent-5 ha fet una reserva. Places disponibles: 0
    Assistent-9 ha cancel·lar una reserva. Places disponibles: 1
    Assistent-7 ha fet una reserva. Places disponibles: 0
    Assistent-3 ha cancel·lar una reserva. Places disponibles: 1
    Assistent-8 ha fet una reserva. Places disponibles: 0
    Assistent-0 no ha pogut cancel·lat una reserva inexistent. Places disponibles: 0
    Assistent-2 no ha pogut cancel·lat una reserva inexistent. Places disponibles: 0
    Assistent-8 ha cancel·lar una reserva. Places disponibles: 1
    Assistent-5 ha fet una reserva. Places disponibles: 0
    Assistent-8 no ha pogut cancel·lat una reserva inexistent. Places disponibles: 0
    Assistent-9 no ha pogut cancel·lat una reserva inexistent. Places disponibles: 0
    Assistent-5 ha cancel·lar una reserva. Places disponibles: 1
    Assistent-7 ha fet una reserva. Places disponibles: 0
    Assistent-7 ha cancel·lar una reserva. Places disponibles: 1
    Assistent-6 ha fet una reserva. Places disponibles: 0
    Assistent-5 ha cancel·lar una reserva. Places disponibles: 1
    Assistent-8 ha fet una reserva. Places disponibles: 0

3. Perquè creus que fa falta la llista i no valdria només amb una variable sencera de reserves?

    Porque hay que saber quién tiene la reserva, no solo cuántas hay.
    Un asistente podría cancelar una reserva que nunca hizo, y se liberarían plazas que no existen. 
    Un mismo asistente podría reservar varias veces.
    No se podría detectar el caso "reserva inexistente" que exige el enunciado.

    La lista guarda la identidad de cada asistente con reserva. Así se valida que solo cancela quien reservó, y el contador de plazas queda coherente con las reservas reales.