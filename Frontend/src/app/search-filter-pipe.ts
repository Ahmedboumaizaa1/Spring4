import { Pipe, PipeTransform } from '@angular/core';
import { Watch } from './model/watch.model';

@Pipe({
  name: 'searchFilter'
})
export class SearchFilterPipe implements PipeTransform {

  transform(list: Watch[], filterText: string): Watch[] {
    if (!list) return [];
    if (!filterText) return list;

    filterText = filterText.toLowerCase();

    return list.filter(item =>
      item.nomWatch?.toLowerCase().includes(filterText)
    );
  }
}
