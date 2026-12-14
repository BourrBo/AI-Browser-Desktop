// FUN_1400098d4 @ 1400098d4

undefined8 * FUN_1400098d4(undefined8 *param_1,undefined8 *param_2,uint param_3)

{
  uint uVar1;
  undefined8 *puVar2;
  uint uVar3;
  
  basic_streambuf<>(param_1);
  *param_1 = std::
             basic_stringbuf<unsigned_short,std::char_traits<unsigned_short>,std::allocator<unsigned_short>_>
             ::vftable;
  uVar3 = (~param_3 & 1) << 2;
  uVar1 = uVar3 | 2;
  if ((param_3 & 2) != 0) {
    uVar1 = uVar3;
  }
  uVar3 = uVar1 | 8;
  if ((param_3 & 8) == 0) {
    uVar3 = uVar1;
  }
  uVar1 = uVar3 | 0x10;
  if ((param_3 & 4) == 0) {
    uVar1 = uVar3;
  }
  puVar2 = param_2;
  if (7 < (ulonglong)param_2[3]) {
    puVar2 = (undefined8 *)*param_2;
  }
  FUN_14000dba0((longlong)param_1,puVar2,param_2[2],uVar1);
  return param_1;
}

