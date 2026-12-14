// FUN_140013d9c @ 140013d9c

basic_stringbuf<char,std::char_traits<char>,std::allocator<char>_> *
FUN_140013d9c(basic_stringbuf<char,std::char_traits<char>,std::allocator<char>_> *param_1,
             uint param_2)

{
  LPVOID pvVar1;
  undefined8 *puVar2;
  
  *(undefined ***)param_1 =
       std::basic_stringbuf<char,std::char_traits<char>,std::allocator<char>_>::vftable;
  std::basic_stringbuf<char,std::char_traits<char>,std::allocator<char>_>::_Tidy(param_1);
  pvVar1 = *(LPVOID *)(param_1 + 0x60);
  *(undefined ***)param_1 = std::basic_streambuf<char,std::char_traits<char>_>::vftable;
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

