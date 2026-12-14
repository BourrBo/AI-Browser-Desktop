// FUN_140004310 @ 140004310

undefined8 * FUN_140004310(undefined8 *param_1,uint param_2)

{
  *param_1 = std::ctype<unsigned_short>::vftable;
  if (*(int *)(param_1 + 4) != 0) {
    FUN_14002d0c8((LPVOID)param_1[3]);
  }
  FUN_14002d0c8((LPVOID)param_1[5]);
  *param_1 = std::_Facet_base::vftable;
  if ((param_2 & 1) != 0) {
    thunk_FUN_14002d0c8(param_1);
  }
  return param_1;
}

