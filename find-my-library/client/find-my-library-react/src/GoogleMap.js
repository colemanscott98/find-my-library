import { useState, useState } from "react";
import { 
    APIProvider,
    Map,
    AdvancedMarker,
    Pin,
    InfoWindow
} from "@vis.gl/react-google-maps"
import { Marker, MarkerClusterer } from "@googlemaps/markerclusterer";



function GoogleMap() {
    const defaultPosition = { lat: 12, lng: 45 };
    const [position, setPosition] = useState(false);
    const [open, setOpen] = useState(false);

    return (
        <APIProvider apiKey={process.env.GOOGLE_MAPS_API_KEY}>
            <div style={{height: "50vh", width: "100%"}}>
                <Map zoom={7} center={defaultPosition} mapId={process.env.GOOGLE_MAPS_MAP_ID}>
                    <AdvancedMarker position={position || defaultPosition} onClick={() => setOpen(true)}>
                        <Pin background={"green"} 
                        borderColor={"red"} 
                        glyphColor={"grey"}/>
                    </AdvancedMarker>

                    {open && (
                        <InfoWindow position={defaultPosition} onCloseClick={() => setOpen(false)}>
                            <p>Information window</p>
                        </InfoWindow>)}

                    <Markers libraries={[]}/>
                </Map>
            </div>
        </APIProvider>
    )

 }

 const Markers = ({libraries}) => {
    return (
        <>
           {libraries.map(library => 
                <AdvancedMarker>
                    <span>📚</span>
                </AdvancedMarker>
           )}
        </>
    )
 }

 export default GoogleMap;
