import { useEffect, useRef, useState } from "react";
import { 
    APIProvider,
    Map,
    AdvancedMarker,
    InfoWindow,
    useMap,
    useJsApiLoader
} from "@vis.gl/react-google-maps"
import { MarkerClusterer } from "@googlemaps/markerclusterer";
import { useNavigate } from 'react-router-dom'; 

 const Markers = ({libraries}) => {
    const map = useMap();
    const [markers, setMarkers] = useState({});
    const clusterer = useRef(null);
    const navigate = useNavigate(); 

    useEffect(() => {
        if(!map) { return; }
        if(!clusterer.current) {
            clusterer.current = new MarkerClusterer({ map });
        }
    }, [map]);

    useEffect(() => {
        clusterer.current?.clearMarkers();
        clusterer.current?.addMarkers(Object.values(markers));
    }, [markers]);
    

    const setMarkerRef = ((marker, key) => {
        if(marker && markers[key]) { return;}
        if(!marker && !markers[key]) { return; }

        setMarkers(prev => {
            if(marker) {
                return {...prev, [key]: marker}
            } else {
                const newMarkers = {...prev};
                delete newMarkers[key];
                return newMarkers;
            }
        })
    })

    const handleMarkerClick = (libraryId) => {
    navigate(`/library/${libraryId}`); 
  };

    return (
        <>
           {libraries.map(library => 
                <AdvancedMarker 
                    position={{lat: library.latitude, lng: library.longitude}} 
                    ref={marker => setMarkerRef(marker, library.key)}
                    onClick={() => handleMarkerClick(library.getId())}
                >
                    <span>📚</span>
                </AdvancedMarker>
           )}
        </>
    )
 }

 export default Markers;