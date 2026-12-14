// FUN_140054b58 @ 140054b58

/* WARNING: Globals starting with '_' overlap smaller symbols at the same address */

void FUN_140054b58(void)

{
  *(undefined ***)((longlong)&DAT_140072fc0 + (longlong)*(int *)(DAT_140072fc0 + 4)) =
       std::basic_ostream<char,std::char_traits<char>_>::vftable;
  *(int *)(&DAT_140072fbc + *(int *)(DAT_140072fc0 + 4)) = *(int *)(DAT_140072fc0 + 4) + -0x10;
  _DAT_140072fd0 = std::ios_base::vftable;
  std::ios_base::_Ios_base_dtor((ios_base *)&DAT_140072fd0);
  return;
}

