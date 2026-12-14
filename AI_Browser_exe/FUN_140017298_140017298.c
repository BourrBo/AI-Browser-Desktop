// FUN_140017298 @ 140017298

undefined8 * FUN_140017298(undefined8 *param_1,longlong *param_2,undefined8 *param_3)

{
  *param_1 = JpErrorBase::vftable;
  param_1[1] = std::exception::vftable;
  param_1[2] = 0;
  param_1[3] = 0;
  __std_exception_copy(param_2 + 1,param_1 + 2);
  *param_1 = JpError<SysError>::vftable;
  param_1[1] = JpError<SysError>::vftable;
  FUN_140015eb8(param_1 + 4,param_2,param_3);
  return param_1;
}

