// FUN_14001dc5c @ 14001dc5c

void FUN_14001dc5c(undefined8 *param_1)

{
  FILE *pFVar1;
  _Lockit local_res10 [8];
  undefined8 *local_res18;
  undefined8 local_38 [7];
  
  *param_1 = _anon_3216043F::Console::Channel::vftable;
  local_res18 = param_1 + 1;
  if (local_res18 != local_38) {
    pFVar1 = (FILE *)*local_res18;
    *local_res18 = 0;
    if (pFVar1 != (FILE *)0x0) {
      FUN_140033bb8(pFVar1);
    }
  }
  std::_Lockit::_Lockit(local_res10,2);
  DAT_1400712d4 = 1;
  std::_Lockit::~_Lockit(local_res10);
  if ((FILE *)*local_res18 != (FILE *)0x0) {
    FUN_140033bb8((FILE *)*local_res18);
  }
  return;
}

