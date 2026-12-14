// FUN_140003ae8 @ 140003ae8

void FUN_140003ae8(undefined8 *param_1)

{
  LPVOID pvVar1;
  undefined8 *puVar2;
  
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
  return;
}

