// FUN_140026330 @ 140026330

longlong * FUN_140026330(longlong *param_1,undefined8 param_2,char param_3,int param_4)

{
  if (param_4 != 0) {
    *param_1 = (longlong)&DAT_140056328;
    param_1[3] = 0;
    param_1[8] = 0;
    param_1[9] = 0;
    param_1[10] = 0;
    param_1[2] = (longlong)std::basic_ios<char,std::char_traits<char>_>::vftable;
  }
  *(undefined ***)((longlong)*(int *)(*param_1 + 4) + (longlong)param_1) =
       std::basic_ostream<char,std::char_traits<char>_>::vftable;
  *(int *)((longlong)*(int *)(*param_1 + 4) + -4 + (longlong)param_1) =
       *(int *)(*param_1 + 4) + -0x10;
  FUN_1400110a4((ios_base *)((longlong)*(int *)(*param_1 + 4) + (longlong)param_1),param_2,param_3);
  return param_1;
}

