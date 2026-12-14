// FUN_140003a14 @ 140003a14

void FUN_140003a14(longlong param_1)

{
  int iVar1;
  LPVOID pvVar2;
  undefined8 *puVar3;
  
  puVar3 = (undefined8 *)(param_1 + -0x80);
  *(undefined ***)((longlong)*(int *)(*(longlong *)(param_1 + -0x88) + 4) + -0x88 + param_1) =
       std::
       basic_ostringstream<unsigned_short,std::char_traits<unsigned_short>,std::allocator<unsigned_short>_>
       ::vftable;
  iVar1 = *(int *)(*(longlong *)(param_1 + -0x88) + 4);
  *(int *)((longlong)iVar1 + -0x8c + param_1) = iVar1 + -0x88;
  *puVar3 = std::
            basic_stringbuf<unsigned_short,std::char_traits<unsigned_short>,std::allocator<unsigned_short>_>
            ::vftable;
  FUN_140004c18((longlong)puVar3);
  *puVar3 = std::basic_streambuf<unsigned_short,std::char_traits<unsigned_short>_>::vftable;
  pvVar2 = *(LPVOID *)(param_1 + -0x20);
  if (pvVar2 != (LPVOID)0x0) {
    if (*(longlong **)((longlong)pvVar2 + 8) != (longlong *)0x0) {
      puVar3 = (undefined8 *)(**(code **)(**(longlong **)((longlong)pvVar2 + 8) + 0x10))();
      if (puVar3 != (undefined8 *)0x0) {
        (**(code **)*puVar3)(puVar3,1);
      }
    }
    thunk_FUN_14002d0c8(pvVar2);
  }
  *(undefined ***)((longlong)*(int *)(*(longlong *)(param_1 + -0x88) + 4) + -0x88 + param_1) =
       std::basic_ostream<unsigned_short,std::char_traits<unsigned_short>_>::vftable;
  iVar1 = *(int *)(*(longlong *)(param_1 + -0x88) + 4);
  *(int *)((longlong)iVar1 + -0x8c + param_1) = iVar1 + -0x10;
  return;
}

