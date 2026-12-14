// FUN_140009ba4 @ 140009ba4

void FUN_140009ba4(longlong param_1)

{
  int iVar1;
  
  *(undefined ***)((longlong)*(int *)(*(longlong *)(param_1 + -0xb0) + 4) + -0xb0 + param_1) =
       std::basic_ifstream<char,std::char_traits<char>_>::vftable;
  iVar1 = *(int *)(*(longlong *)(param_1 + -0xb0) + 4);
  *(int *)((longlong)iVar1 + -0xb4 + param_1) = iVar1 + -0xb0;
  FUN_140009b00((basic_filebuf<char,std::char_traits<char>_> *)(param_1 + -0xa0));
  *(undefined ***)((longlong)*(int *)(*(longlong *)(param_1 + -0xb0) + 4) + -0xb0 + param_1) =
       std::basic_istream<char,std::char_traits<char>_>::vftable;
  iVar1 = *(int *)(*(longlong *)(param_1 + -0xb0) + 4);
  *(int *)((longlong)iVar1 + -0xb4 + param_1) = iVar1 + -0x18;
  return;
}

