// FUN_14000a3a4 @ 14000a3a4

void FUN_14000a3a4(longlong param_1)

{
  ios_base *piVar1;
  
  piVar1 = (ios_base *)(param_1 + 0x90);
  FUN_140009c74((longlong)piVar1);
  *(undefined ***)piVar1 = std::ios_base::vftable;
  std::ios_base::_Ios_base_dtor(piVar1);
  return;
}

