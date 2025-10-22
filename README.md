# Network and Threading - Client-Server System

## Overview

You need to create a Client- Server System where the server will store data and clients will be able to add data to the server remotely.
Data :

```txt
Person :
    Id
    Name
    User_type
    Address
```

Clients will be able to request data from the server using the “Get_all” function. Server will send the client all the person’s added by all clients. Clients will also be able to call “Get_mine” to get all of it’s added data back [Server will only send back the data that client had added].You need to be able to add data from multiple clients at the same time.
