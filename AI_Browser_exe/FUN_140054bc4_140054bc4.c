// FUN_140054bc4 @ 140054bc4

/* WARNING: Globals starting with '_' overlap smaller symbols at the same address */

void FUN_140054bc4(void)

{
  *(undefined ***)((longlong)&DAT_1400730e0 + (longlong)*(int *)(DAT_1400730e0 + 4)) =
       std::basic_ostream<char,std::char_traits<char>_>::vftable;
  *(int *)(&DAT_1400730dc + *(int *)(DAT_1400730e0 + 4)) = *(int *)(DAT_1400730e0 + 4) + -0x10;
  _DAT_1400730f0 = std::ios_base::vftable;
  std::ios_base::_Ios_base_dtor((ios_base *)&DAT_1400730f0);
  return;
}

