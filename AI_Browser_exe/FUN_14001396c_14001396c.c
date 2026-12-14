// FUN_14001396c @ 14001396c

void FUN_14001396c(longlong param_1)

{
  basic_stringbuf<char,std::char_traits<char>,std::allocator<char>_> *this;
  int iVar1;
  LPVOID pvVar2;
  undefined8 *puVar3;
  
  this = (basic_stringbuf<char,std::char_traits<char>,std::allocator<char>_> *)(param_1 + -0x80);
  *(undefined ***)((longlong)*(int *)(*(longlong *)(param_1 + -0x88) + 4) + -0x88 + param_1) =
       std::basic_ostringstream<char,std::char_traits<char>,std::allocator<char>_>::vftable;
  iVar1 = *(int *)(*(longlong *)(param_1 + -0x88) + 4);
  *(int *)((longlong)iVar1 + -0x8c + param_1) = iVar1 + -0x88;
  *(undefined ***)this =
       std::basic_stringbuf<char,std::char_traits<char>,std::allocator<char>_>::vftable;
  std::basic_stringbuf<char,std::char_traits<char>,std::allocator<char>_>::_Tidy(this);
  *(undefined ***)this = std::basic_streambuf<char,std::char_traits<char>_>::vftable;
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
       std::basic_ostream<char,std::char_traits<char>_>::vftable;
  iVar1 = *(int *)(*(longlong *)(param_1 + -0x88) + 4);
  *(int *)((longlong)iVar1 + -0x8c + param_1) = iVar1 + -0x10;
  return;
}

