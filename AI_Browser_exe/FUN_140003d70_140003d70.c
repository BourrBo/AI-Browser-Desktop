// FUN_140003d70 @ 140003d70

void FUN_140003d70(longlong param_1)

{
  ios_base *piVar1;
  
  piVar1 = (ios_base *)(param_1 + 0x88);
  FUN_140003a14((longlong)piVar1);
  *(undefined ***)piVar1 = std::ios_base::vftable;
  std::ios_base::_Ios_base_dtor(piVar1);
  return;
}

