import { Model } from "./model.model";
import { Image } from "./Image.model";

export class Watch {
    idwatch?: number;
    nomWatch!: string;
    desWatch?: string;
    prixWatch?: number;
    dateCreation?: any;
    model?: Model;
    emailwatch?: string;
    image?: Image;
    imageStr?: string;
    images!: Image[];
}
