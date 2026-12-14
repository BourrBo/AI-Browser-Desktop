// FUN_14000a374 @ 14000a374

void FUN_14000a374(longlong param_1)

{
  ios_base *piVar1;
  
  piVar1 = (ios_base *)(param_1 + 0xb0);
  FUN_140009ba4((longlong)piVar1);
  *(undefined ***)piVar1 = std::ios_base::vftable;
  std::ios_base::_Ios_base_dtor(piVar1);
  return;
}

