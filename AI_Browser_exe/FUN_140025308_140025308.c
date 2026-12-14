// FUN_140025308 @ 140025308

void FUN_140025308(void)

{
  _Lockit local_res8 [32];
  
  std::_Lockit::_Lockit(local_res8,0);
  _Deletegloballocale(&DAT_140072f28);
  DAT_140072f28 = 0;
  std::_Lockit::~_Lockit(local_res8);
  return;
}

