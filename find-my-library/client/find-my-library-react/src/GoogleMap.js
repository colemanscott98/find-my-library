import { useState } from "react";
import { 
    APIProvider,
    Map,
    AdvancedMarker,
    Pin,
    InfoWindow
} from "@vis.gl/react-google-maps"

function GoogleMap() {
    const defaultPosition = { lat: 12, lng: 45 };
    const [position, setPosition] = useState(false);
    const [open, setOpen] = useState(false);

    return (
        <APIProvider apiKey="AIzaSyA5UnPBQN0PnmL9x5M52x7yEpQ5MV8qcC4">
            <div style={{height: "50vh", width: "100%"}}>
                <Map zoom={7} center={defaultPosition} mapId="76428f9cff90eac7470dbc22">
                    <AdvancedMarker position={position || defaultPosition} onClick={() => setOpen(true)}>
                        <Pin background={"green"} 
                        borderColor={"red"} 
                        glyphColor={"grey"}/>
                    </AdvancedMarker>

                    {open && (
                        <InfoWindow position={defaultPosition} onCloseClick={() => setOpen(false)}>
                            <p>Information window</p>
                        </InfoWindow>)}
                </Map>
            </div>
        </APIProvider>
    )

 }

 export default GoogleMap;
