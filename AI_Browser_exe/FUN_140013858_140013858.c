// FUN_140013858 @ 140013858

longlong * FUN_140013858(longlong *param_1,int param_2)

{
  longlong *plVar1;
  
  if (param_2 != 0) {
    *param_1 = (longlong)&DAT_140056430;
    param_1[0x12] = 0;
    param_1[0x17] = 0;
    param_1[0x18] = 0;
    param_1[0x19] = 0;
    param_1[0x11] = (longlong)std::basic_ios<char,std::char_traits<char>_>::vftable;
  }
  *(undefined ***)((longlong)*(int *)(*param_1 + 4) + (longlong)param_1) =
       std::basic_ostream<char,std::char_traits<char>_>::vftable;
  *(int *)((longlong)*(int *)(*param_1 + 4) + -4 + (longlong)param_1) =
       *(int *)(*param_1 + 4) + -0x10;
  plVar1 = param_1 + 1;
  FUN_1400110a4((ios_base *)((longlong)*(int *)(*param_1 + 4) + (longlong)param_1),plVar1,'\0');
  *(undefined ***)((longlong)*(int *)(*param_1 + 4) + (longlong)param_1) =
       std::basic_ostringstream<char,std::char_traits<char>,std::allocator<char>_>::vftable;
  *(int *)((longlong)*(int *)(*param_1 + 4) + -4 + (longlong)param_1) =
       *(int *)(*param_1 + 4) + -0x88;
  basic_streambuf<>(plVar1);
  *plVar1 = (longlong)
            std::basic_stringbuf<char,std::char_traits<char>,std::allocator<char>_>::vftable;
  param_1[0xe] = 0;
  *(undefined4 *)(param_1 + 0xf) = 4;
  return param_1;
}

