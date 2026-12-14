// FUN_140004284 @ 140004284

undefined8 * FUN_140004284(undefined8 *param_1,uint param_2)

{
  LPVOID pvVar1;
  undefined8 *puVar2;
  
  *param_1 = std::
             basic_stringbuf<unsigned_short,std::char_traits<unsigned_short>,std::allocator<unsigned_short>_>
             ::vftable;
  FUN_140004c18((longlong)param_1);
  pvVar1 = (LPVOID)param_1[0xc];
  *param_1 = std::basic_streambuf<unsigned_short,std::char_traits<unsigned_short>_>::vftable;
  if (pvVar1 != (LPVOID)0x0) {
    if (*(longlong **)((longlong)pvVar1 + 8) != (longlong *)0x0) {
      puVar2 = (undefined8 *)(**(code **)(**(longlong **)((longlong)pvVar1 + 8) + 0x10))();
      if (puVar2 != (undefined8 *)0x0) {
        (**(code **)*puVar2)(puVar2,1);
      }
    }
    thunk_FUN_14002d0c8(pvVar1);
  }
  if ((param_2 & 1) != 0) {
    thunk_FUN_14002d0c8(param_1);
  }
  return param_1;
}

