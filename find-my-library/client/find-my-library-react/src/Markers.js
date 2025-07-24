import { useEffect, useRef, useState } from "react";
import { 
    AdvancedMarker,
    useMap,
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
    navigate(`/find-a-library/${libraryId}`); 
  };

    return (
        <>
           {libraries.map(library => 
                <AdvancedMarker 
                    key={library.libraryId}
                    position={{lat: library.latitude, lng: library.longitude}} 
                    ref={marker => setMarkerRef(marker, library.libraryId)}
                    onClick={() => handleMarkerClick(library.libraryId)}
                >
                    <span style={{fontSize: "24px"}}>📚</span>
                </AdvancedMarker>
           )}
        </>
    )
 }

 export default Markers;