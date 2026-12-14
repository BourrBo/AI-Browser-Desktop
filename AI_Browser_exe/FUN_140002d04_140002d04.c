// FUN_140002d04 @ 140002d04

undefined8 * FUN_140002d04(undefined8 *param_1,longlong param_2)

{
  undefined8 *puVar1;
  
  *param_1 = JpErrorBase::vftable;
  param_1[1] = std::exception::vftable;
  param_1[2] = 0;
  param_1[3] = 0;
  __std_exception_copy((longlong *)(param_2 + 0x10),param_1 + 2);
  *param_1 = JpError<std::runtime_error>::vftable;
  param_1[1] = JpError<std::runtime_error>::vftable;
  param_1[4] = 0;
  param_1[5] = 0;
  param_1[6] = 0;
  param_1[7] = 0;
  puVar1 = (undefined8 *)(param_2 + 0x20);
  if (0xf < *(ulonglong *)(param_2 + 0x38)) {
    puVar1 = *(undefined8 **)(param_2 + 0x20);
  }
  FUN_140001a3c(param_1 + 4,puVar1,*(ulonglong *)(param_2 + 0x30));
  return param_1;
}

