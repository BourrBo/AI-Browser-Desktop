// FUN_14000975c @ 14000975c

longlong * FUN_14000975c(longlong *param_1,undefined8 *param_2,uint param_3,int param_4)

{
  if (param_4 != 0) {
    *param_1 = (longlong)&DAT_1400560d8;
    param_1[0x13] = 0;
    param_1[0x18] = 0;
    param_1[0x19] = 0;
    param_1[0x1a] = 0;
    param_1[0x12] =
         (longlong)std::basic_ios<unsigned_short,std::char_traits<unsigned_short>_>::vftable;
  }
  *(undefined ***)((longlong)*(int *)(*param_1 + 4) + (longlong)param_1) =
       std::basic_istream<unsigned_short,std::char_traits<unsigned_short>_>::vftable;
  *(int *)((longlong)*(int *)(*param_1 + 4) + -4 + (longlong)param_1) =
       *(int *)(*param_1 + 4) + -0x18;
  param_1[1] = 0;
  FUN_140006c10((ios_base *)((longlong)*(int *)(*param_1 + 4) + (longlong)param_1),param_1 + 2,'\0')
  ;
  *(undefined ***)((longlong)*(int *)(*param_1 + 4) + (longlong)param_1) =
       std::
       basic_istringstream<unsigned_short,std::char_traits<unsigned_short>,std::allocator<unsigned_short>_>
       ::vftable;
  *(int *)((longlong)*(int *)(*param_1 + 4) + -4 + (longlong)param_1) =
       *(int *)(*param_1 + 4) + -0x90;
  FUN_1400098d4(param_1 + 2,param_2,param_3 | 1);
  return param_1;
}

